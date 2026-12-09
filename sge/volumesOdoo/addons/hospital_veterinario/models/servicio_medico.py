# -*- coding: utf-8 -*-

from odoo import models, fields, api


class servicio_medico(models.Model):
    _name = 'hospital_veterinario.servicio_medico'
    _description = 'hospital_veterinario.servicio_medico'

    nombre_servicio = fields.Char()
    precio_base = fields.Char()
    es_urgencia = fields.Boolean()