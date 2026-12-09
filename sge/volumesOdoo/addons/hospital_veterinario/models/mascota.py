# -*- coding: utf-8 -*-

from odoo import models, fields, api
from datetime import date


class mascota(models.Model):
    _name = 'hospital_veterinario.mascota'
    _description = 'hospital_veterinario.mascota'

    name = fields.Char()
    especie = fields.Char()
    raza = fields.Char()
    fecha_nacimiento = fields.Date()
    edad_anios = fields.Date()

    mascota_id = fields.Many2one(
        'hospital_veterinario.propietario'
    )

    tratamientos = fields.One2many(
        'hospital_veterinario.tratamiento',
        'tratamiento_id'
    )

    @api.depends('edad_anios')
    def _edad_(self):
        hoy = date.today()
        anios = hoy.year - fecha_nacimiento.year
        return anios

        