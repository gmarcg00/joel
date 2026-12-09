# -*- coding: utf-8 -*-

from odoo import models, fields, api


class veterinario(models.Model):
    _name = 'hospital_veterinario.veterinario'
    _description = 'hospital_veterinario.veterinario'

    name = fields.Char()
    num_colegiado = fields.Integer()
    especialidad = fields.Char()

    tratamientos = fields.One2many(
        'hospital_veterinario.tratamiento',
        'tratamiento_id'
    )