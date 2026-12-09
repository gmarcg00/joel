# -*- coding: utf-8 -*-

from odoo import models, fields, api


class propietario(models.Model):
    _name = 'hospital_veterinario.propietario'
    _description = 'hospital_veterinario.propietario'

    name = fields.Char()
    dni = fields.Char()
    email = fields.Char()
    telefono = fields.Char()

    mascotas = fields.One2many(
        'hospital_veterinario.mascota',
        'mascota_id'
    )